import random, re, sys, time, urllib.parse, urllib.request
from concurrent.futures import ThreadPoolExecutor
from http.cookiejar import CookieJar

BASE = "http://localhost:8080/ems"
USERS = int(sys.argv[1]) if len(sys.argv) > 1 else 100
THREADS = 10
PASSWORD = "LoadTest#123"
RUN = int(time.time())

def client():
    return urllib.request.build_opener(urllib.request.HTTPCookieProcessor(CookieJar()))

def post(web, path, data):
    page = web.open(BASE + path, timeout=30).read().decode()
    data["csrf"] = re.search(r'name="csrf" value="([^"]+)"', page).group(1)
    return web.open(BASE + path, urllib.parse.urlencode(data).encode(), timeout=30)

def register(i):
    try:
        r = post(client(), "/register", {
            "name": f"Test User {i}", "dob": f"{random.randint(1970, 2004)}-{random.randint(1, 12):02d}-15",
            "gender": random.choice(["Female", "Male", "Other"]), "address": f"{i} Test Street",
            "city": random.choice(["Pune", "Mumbai", "Nagpur", "Nashik"]), "state": "Maharashtra",
            "loginId": f"loadtest_{RUN}_{i}", "password": PASSWORD})
        return r.geturl().endswith("/login")
    except Exception as e:
        print("register:", e)
        return False

def use_app(i):
    start = time.time()
    try:
        r = post(client(), "/login", {"loginId": f"loadtest_{RUN}_{i}", "password": PASSWORD})
        r.read()
        return r.geturl().endswith("/welcome"), time.time() - start
    except Exception as e:
        print("login:", e)
        return False, time.time() - start

with ThreadPoolExecutor(THREADS) as pool:
    t = time.time()
    ok = sum(pool.map(register, range(USERS)))
    print(f"Registered {ok}/{USERS} in {time.time() - t:.1f}s")
    t = time.time()
    results = list(pool.map(use_app, range(USERS)))
    took = time.time() - t
    times = sorted(d for _, d in results)
    print(f"Logins OK {sum(s for s, _ in results)}/{USERS}, {USERS / took:.1f} per second")
    print(f"Median {times[len(times) // 2]:.2f}s, 95th percentile {times[int(len(times) * 0.95)]:.2f}s")

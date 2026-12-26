local value = redis.call("GET", KEYS[1])

if not value then
	return 0
end

local created = redis.call("SET", KEYS[2], ARGV[1], "EX", ARGV[2], "NX")

if not created then
	return -1
end

redis.call("DEL", KEYS[1])

return 1

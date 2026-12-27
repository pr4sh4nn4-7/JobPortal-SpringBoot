-- KEYS[1] = user-sessions:<userId>
-- ARGV[1] = "refresh-token:"

-- get every token hash of this user
local hashes = redis.call("SMEMBERS", KEYS[1])

-- delete each token
for _, hash in ipairs(hashes) do
	redis.call("DEL", ARGV[1] .. hash)
end

-- delete the list itself
redis.call("DEL", KEYS[1])

return #hashes

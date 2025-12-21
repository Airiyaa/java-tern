#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
BCrypt密码验证工具
用于验证SQL脚本中的哈希值对应的明文密码
"""

import bcrypt

# SQL脚本中的哈希值
hash_from_db = "$2a$10$N.ZOn9G6/YLFixAOPMg/h.z7pCu6v2XyFDtC4q0ZH1WCW5LQ.k8KS"

# 常见密码列表
common_passwords = [
    "123456",
    "admin",
    "admin123", 
    "password",
    "888888",
    "000000",
    "111111",
    "123456789",
    "12345678"
]

print("验证SQL脚本中的BCrypt哈希值...")
print(f"哈希值: {hash_from_db}\n")

# 注意：Python的bcrypt库生成的是$2b$，但可以验证$2a$
hash_bytes = hash_from_db.encode('utf-8')

found = False
for pwd in common_passwords:
    pwd_bytes = pwd.encode('utf-8')
    if bcrypt.checkpw(pwd_bytes, hash_bytes):
        print(f"✅ 找到匹配密码: {pwd}")
        found = True
        break
    else:
        print(f"❌ {pwd} - 不匹配")

if not found:
    print("\n未找到匹配的密码，请手动测试其他密码")

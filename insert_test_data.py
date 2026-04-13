import pymysql
from datetime import datetime, timedelta

conn = pymysql.connect(
    host='localhost',
    user='root',
    password='123456',
    database='ccnuf',
    charset='utf8mb4'
)

cursor = conn.cursor()

now = datetime.now()

users = [
    ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'admin@ccnu.edu.cn', '系统管理员', '欢迎来到CCNUF校园论坛'),
    ('study2024', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'study@ccnu.edu.cn', '学习委员', '热爱学习，热爱生活'),
    ('foodie', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'foodie@ccnu.edu.cn', '美食达人', '探索校园美食，分享美味'),
    ('sports', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'sports@ccnu.edu.cn', '体育部', '热爱运动，热爱篮球'),
    ('trade2024', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'trade@ccnu.edu.cn', '二手小贩', '二手交易，找我靠谱'),
    ('techlover', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'tech@ccnu.edu.cn', '技术宅', '编程爱好者，欢迎交流技术'),
    ('musicfan', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'music@ccnu.edu.cn', '音乐发烧友', '吉他爱好者，欢迎音乐交流'),
    ('artlife', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 'art@ccnu.edu.cn', '艺术生', '美术学院，热爱绘画'),
]

print("插入用户数据...")
for user in users:
    sql = "INSERT INTO users (username, password, email, nickname, bio, create_time) VALUES (%s, %s, %s, %s, %s, %s)"
    cursor.execute(sql, user + (now,))
print(f"已插入 {len(users)} 个用户")

posts = [
    ('欢迎来到CCNUF校园论坛', '这是校园论坛的第一个帖子，欢迎大家来到CCNUF校园论坛！在这里你可以讨论学习、生活、校园活动等各种话题。结交新朋友，分享校园点滴！', 1, 'admin', '公告', 42, 15),
    ('期中考试复习资料分享', '整理了一些期末考试的复习资料，包含重点难点分析、历年真题等。需要的小伙伴可以留言私信我。涵盖：高数、线性代数、概率论、C语言程序设计等科目。', 2, 'study2024', '学习', 128, 45),
    ('校园美食推荐', '推荐几家校园周边好吃的店：\n1. 川菜馆 - 性价比高，水煮肉片必点\n2. 火锅店 - 冬天必备，三五好友聚餐首选\n3. 日料店 - 寿司和拉面都很正宗\n4. 烧烤摊 - 夜宵最佳选择', 3, 'foodie', '生活', 89, 32),
    ('篮球队招新', '校篮球队现在开始招新啦！只要你热爱篮球，都可以来报名参加。每周三下午训练，周六有比赛。零基础也可以加入，会有学长学姐带！报名请联系体育部。', 4, 'sports', '活动', 56, 18),
    ('二手交易信息', '出售二手教材：\n- 高等数学（第七版）30元\n- 线性代数 25元\n- 概率论与数理统计 28元\n- 大学英语教材 20元\n有意者请联系，量大可优惠！', 5, 'trade2024', '交易', 23, 8),
    ('Python编程入门讲座', '本周六下午2点，在计算机学院报告厅举办Python编程入门讲座，欢迎对编程感兴趣的同学参加！可带电脑现场实践。', 6, 'techlover', '学习', 67, 22),
    ('吉他社招新', '吉他社开始招新啦！无论你是零基础还是有一定基础，都可以加入我们。每周有社团活动，定期举办音乐会。爱好音乐的你千万不要错过！', 7, 'musicfan', '活动', 45, 16),
    ('校园写生活动', '美术学院组织的校园写生活动，邀请各位同学一起用画笔描绘美丽的校园春色。本周六上午9点东操场集合，画具由社团提供。', 8, 'artlife', '活动', 34, 12),
    ('期末备考交流群', '建立一个期末备考交流群，方便大家讨论问题、分享资料。有各科目的学霸坐镇，欢迎加入！加微信：ccnu2024', 2, 'study2024', '学习', 95, 38),
    ('校园兼职信息', '发布几条校园兼职信息：\n1. 图书馆助管员 - 时薪20元\n2. 食堂打饭员 - 包吃时薪18元\n3. 快递代取 - 每单3-5元\n4. 家教 - 时薪50-100元', 5, 'trade2024', '生活', 78, 25),
]

print("插入帖子数据...")
for i, post in enumerate(posts):
    create_time = now - timedelta(days=10-i)
    sql = "INSERT INTO posts (title, content, user_id, username, category, likes, comments, create_time, update_time) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s)"
    cursor.execute(sql, post + (create_time, create_time))
print(f"已插入 {len(posts)} 个帖子")

comments = [
    (1, 2, 'study2024', '欢迎欢迎！终于有校园论坛了'),
    (1, 3, 'foodie', '太棒了！期待已久'),
    (2, 1, 'admin', '感谢分享！资料很有用'),
    (2, 3, 'foodie', '学习资料太需要了，收藏了'),
    (2, 4, 'sports', '可以分享其他科目吗？'),
    (3, 2, 'study2024', '日料店在哪？求具体地址'),
    (3, 4, 'sports', '烧烤摊推荐！特别好吃'),
    (3, 6, 'techlover', '川菜馆的水煮肉片确实不错'),
    (4, 2, 'study2024', '想加入！周三几点训练？'),
    (4, 5, 'trade2024', '支持！热爱篮球的同学们冲'),
    (5, 2, 'study2024', '高数书还在吗？想要'),
    (5, 6, 'techlover', '线性代数资料求转让'),
    (6, 2, 'study2024', '周六有时间，一定去！'),
    (6, 7, 'musicfan', '编程爱好者前来支持'),
    (7, 8, 'artlife', '吉他社太棒了！想加入'),
]

print("插入评论数据...")
for i, comment in enumerate(comments):
    create_time = now - timedelta(hours=12-i)
    sql = "INSERT INTO comments (post_id, user_id, username, content, create_time) VALUES (%s, %s, %s, %s, %s)"
    cursor.execute(sql, comment + (create_time,))
print(f"已插入 {len(comments)} 条评论")

favorites = [
    (2, 1), (2, 2), (2, 6),
    (3, 3), (3, 5),
    (4, 4), (4, 7),
    (5, 5), (5, 9),
    (6, 6), (6, 2),
    (7, 7),
    (8, 8),
]

print("插入收藏数据...")
for fav in favorites:
    sql = "INSERT INTO favorites (user_id, post_id, create_time) VALUES (%s, %s, %s)"
    cursor.execute(sql, fav + (now,))
print(f"已插入 {len(favorites)} 条收藏")

conn.commit()
print("\n=== 测试数据插入完成！===")

cursor.execute("SELECT COUNT(*) FROM users")
print(f"用户总数: {cursor.fetchone()[0]}")
cursor.execute("SELECT COUNT(*) FROM posts")
print(f"帖子总数: {cursor.fetchone()[0]}")
cursor.execute("SELECT COUNT(*) FROM comments")
print(f"评论总数: {cursor.fetchone()[0]}")
cursor.execute("SELECT COUNT(*) FROM favorites")
print(f"收藏总数: {cursor.fetchone()[0]}")

cursor.close()
conn.close()

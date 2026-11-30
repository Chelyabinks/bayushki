package com.sleepclub.app

object NightMessages {
    private val strikeNotices = listOf(
        "📵 Телефон экраном вниз! 🌙",
        "🦉 Пора под одеяло! 🛏️",
        "🌝 Экран получил своё внимание. Теперь очередь подушки. 🧸",
        "📋 Забудь о своем дурацком телефоне хотя бы на ночь! 📵",
    )

    fun strikeNotice(at: Long): String = strikeNotices.random(kotlin.random.Random(at))

    private val eliminated = listOf(
        "🥰 Мы надеялись, что вы сделаете выводы. Вы сделали другое. 😭",
        "🕊️ Нам нечего добавить. Вы всё сказали своими действиями. 💀",
        "📱 Официально: телефон выиграл этот раунд. 🏁",
        "😇 Нам было приятно в вас ошибаться. Больше не придётся. 🎉",
    )
    private val out = listOf(
        "⚰️\n Мы возлагали на этого участника определённые надежды. Напрасно.",
        "💀\n Журнал всё сказал. Нам нечего добавить.",
        "☠️\n Это уже не случайность. Это характеристика.",
    )
    private val clean = listOf(
        "😍 Вся группа пережила отбой без нарушений. 🎉",
        "🌝 Ни одной поимки. Так и запишем: ночь удалась. 🥳",
        "😎 УРА! Сегодня никто не разочаровал! 🤩",
    )

    private val personalClean = listOf(
        "🏆 Невероятно! Вы справились с базовой задачей. 🏅",
        "📵 Вы доказали, что способны отложить телефон до утра. Мы потрясены. 💐",
        "🎉 Поздравляем с успешно пережитой ночью! Неужели дисциплина всё-таки вам знакома? 🥹",
    )

    fun personalClean(memberId: Long, wake: Long) =
        personalClean[Math.floorMod(memberId + wake / 86_400_000, personalClean.size.toLong()).toInt()]

    fun elimination() = eliminated.random()
    fun out(memberId: Long, at: Long?) = out[Math.floorMod(memberId + (at ?: 0), out.size.toLong()).toInt()]
    fun clean(memberId: Long, wake: Long) = clean[Math.floorMod(memberId + wake / 86_400_000, clean.size.toLong()).toInt()]
}

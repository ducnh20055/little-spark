package com.example.littlespark.repository

import com.example.littlespark.model.KidsStoryItem
import com.example.littlespark.model.StoryPage
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class KidsStoryRepository {
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun getStories(): List<KidsStoryItem> {
        return try {
            val snapshot = firestore.collection("kids_stories")
                .get()
                .await()
            val list = snapshot.toObjects(KidsStoryItem::class.java)
            if (list.isNotEmpty()) list.sortedBy { it.sortOrder } else defaultStories()
        } catch (_: Exception) {
            defaultStories()
        }
    }

    private fun defaultStories(): List<KidsStoryItem> = listOf(
        KidsStoryItem(
            id = "story_1",
            title = "The Little Brave Bunny",
            titleVi = "Chú thỏ nhỏ dũng cảm",
            coverEmoji = "🐰",
            category = "Animals & Friends",
            pages = listOf(
                StoryPage(1, "Once upon a time, there was a little bunny named Hop.", "Ngày xửa ngày xưa, có một chú thỏ nhỏ tên là Hop.", "bunny: chú thỏ, little: nhỏ", "Phonics: b-u-n-n-y", "🐰"),
                StoryPage(2, "Hop loved jumping across the green meadow every morning.", "Hop rất thích nhảy qua đồng cỏ xanh mướt mỗi buổi sáng.", "meadow: đồng cỏ, jumping: nhảy", "Phonics: j-u-m-p-i-n-g", "🌿"),
                StoryPage(3, "One day, Hop helped a lost little bird find its nest.", "Một ngày nọ, Hop đã giúp một chú chim nhỏ bị lạc tìm thấy tổ của mình.", "helped: giúp đỡ, nest: tổ chim", "Phonics: n-e-s-t", "🐤"),
                StoryPage(4, "All the animals cheered and thanked brave little Hop.", "Tất cả các loài động vật reo hò và cảm ơn chú thỏ nhỏ dũng cảm.", "brave: dũng cảm, cheered: reo hò", "Phonics: b-r-a-v-e", "🌟")
            ),
            sortOrder = 1
        ),
        KidsStoryItem(
            id = "story_2",
            title = "Sammy the Smart Squirrel",
            titleVi = "Chú sóc thông minh Sammy",
            coverEmoji = "🐿️",
            category = "Forest Adventures",
            pages = listOf(
                StoryPage(1, "Sammy lived in a tall oak tree in the sunny forest.", "Sammy sống trong một cây sồi cao ở khu rừng đầy nắng.", "squirrel: con sóc, oak tree: cây sồi", "Phonics: s-q-u-i-r-r-e-l", "🌳"),
                StoryPage(2, "He gathered shiny acorns to share with his forest friends.", "Chú thu thập những quả sồi sáng bóng để chia sẻ với bạn bè trong rừng.", "gathered: thu thập, acorns: quả sồi", "Phonics: a-c-o-r-n-s", "🌰"),
                StoryPage(3, "Sharing makes everyone happy and brings big smiles.", "Chia sẻ làm cho mọi người hạnh phúc và mang lại những nụ cười rạng rỡ.", "sharing: chia sẻ, smiles: nụ cười", "Phonics: s-h-a-r-i-n-g", "😊"),
                StoryPage(4, "Sammy became the kindest friend in the whole woodland.", "Sammy trở thành người bạn tốt bụng nhất trong cả khu rừng.", "kindest: tốt bụng nhất, woodland: khu rừng", "Phonics: k-i-n-d", "💖")
            ),
            sortOrder = 2
        ),
        KidsStoryItem(
            id = "story_3",
            title = "The Rainbow Magic Star",
            titleVi = "Ngôi sao phép thuật cầu vồng",
            coverEmoji = "⭐",
            category = "Magic & Dreams",
            pages = listOf(
                StoryPage(1, "High up in the night sky, a tiny star wanted to shine bright.", "Tít trên cao bầu trời đêm, một ngôi sao nhỏ muốn tỏa sáng rực rỡ.", "tiny star: ngôi sao nhỏ, shine: tỏa sáng", "Phonics: s-t-a-r", "✨"),
                StoryPage(2, "It painted colorful rainbows across the sleepy clouds.", "Nó vẽ những chiếc cầu vồng đầy màu sắc lên những đám mây đang buồn ngủ.", "rainbow: cầu vồng, clouds: mây", "Phonics: r-a-i-n-b-o-w", "🌈"),
                StoryPage(3, "Children below looked up and clapped with pure joy.", "Những đứa trẻ bên dưới ngước nhìn lên và vỗ tay với niềm vui thuần khiết.", "children: trẻ em, joy: niềm vui", "Phonics: j-o-y", "👧👦"),
                StoryPage(4, "The little star smiled, knowing dreams really come true.", "Ngôi sao nhỏ mỉm cười, biết rằng những giấc mơ thực sự trở thành sự thật.", "dreams: giấc mơ, true: sự thật", "Phonics: d-r-e-a-m-s", "💫")
            ),
            sortOrder = 3
        ),
        KidsStoryItem(
            id = "story_4",
            title = "Oliver's Ocean Adventure",
            titleVi = "Cuộc phiêu lưu đại dương của Oliver",
            coverEmoji = "🐳",
            category = "Ocean Wonders",
            pages = listOf(
                StoryPage(1, "Oliver the little blue whale swam across the deep blue sea.", "Oliver chú cá voi xanh nhỏ bơi qua vùng biển sâu thẳm.", "whale: cá voi, sea: biển", "Phonics: w-h-a-l-e", "🐳"),
                StoryPage(2, "He played hide and seek with friendly pink dolphins.", "Chú chơi trốn tìm với những chú cá heo hồng thân thiện.", "dolphins: cá heo, friendly: thân thiện", "Phonics: d-o-l-p-h-i-n", "🐬"),
                StoryPage(3, "They discovered a glowing coral castle full of pearls.", "Chúng phát hiện ra một lâu đài san hô phát sáng đầy những viên ngọc trai.", "coral: san hô, pearls: ngọc trai", "Phonics: c-o-r-a-l", "🏰"),
                StoryPage(4, "What a wonderful day in the magical underwater world!", "Thật là một ngày tuyệt vời trong thế giới dưới nước kỳ diệu!", "wonderful: tuyệt vời, magical: kỳ diệu", "Phonics: m-a-g-i-c", "🌊")
            ),
            sortOrder = 4
        ),
        KidsStoryItem(
            id = "story_5",
            title = "Penny's Pastel Painting",
            titleVi = "Bức tranh màu pastel của Penny",
            coverEmoji = "🎨",
            category = "Art & Creativity",
            pages = listOf(
                StoryPage(1, "Penny held her magic brush and a palette of pastel paints.", "Penny cầm chiếc cọ phép thuật và bảng màu pastel.", "brush: cọ vẽ, palette: bảng màu", "Phonics: b-r-u-s-h", "🖌️"),
                StoryPage(2, "She painted a fluffy cloud dancing with a smiling sun.", "Cô vẽ một đám mây xốp đang nhảy múa với mặt trời mỉm cười.", "fluffy: xốp mềm, dancing: nhảy múa", "Phonics: c-l-o-u-d", "☁️"),
                StoryPage(3, "Every stroke of color brought her imaginative world to life.", "Mỗi nét vẽ màu sắc làm cho thế giới tưởng tượng của cô trở nên sống động.", "imagorative: tưởng tượng, life: cuộc sống", "Phonics: w-o-r-l-d", "🖼️"),
                StoryPage(4, "Art is wonderful when shared with loving friends.", "Nghệ thuật thật tuyệt vời khi được chia sẻ với những người bạn yêu thương.", "art: nghệ thuật, friends: bạn bè", "Phonics: a-r-t", "🎨")
            ),
            sortOrder = 5
        )
    )
}

package com.example.data

import com.example.R
import com.example.model.BreedCategory
import com.example.model.FoodSafety
import com.example.model.PantryItem
import com.example.model.RatAction
import com.example.model.RatBehavior
import com.example.model.RatBreedInfo
import com.example.model.RatFact
import com.example.model.RatMood
import com.example.model.RatTreat
import com.example.model.RatVariety
import com.example.model.TreatKind

object RatCatalog {

    val treats: List<RatTreat> = listOf(
        RatTreat(
            id = "pea",
            name = "Sweet Pea",
            note = "Great for pea-fishing bowls!",
            kind = TreatKind.GREEN_PEA,
            contentmentBoost = 0.12f,
            energyBoost = 0.08f,
            trustBoost = 0.06f
        ),
        RatTreat(
            id = "blueberry",
            name = "Blueberry",
            note = "Antioxidant-rich favorite",
            kind = TreatKind.BLUEBERRY,
            contentmentBoost = 0.15f,
            energyBoost = 0.10f,
            trustBoost = 0.07f
        ),
        RatTreat(
            id = "yogie",
            name = "Yogurt Drop",
            note = "Sweet reward in moderation",
            kind = TreatKind.YOGURT_DROP,
            contentmentBoost = 0.18f,
            energyBoost = 0.12f,
            trustBoost = 0.08f
        ),
        RatTreat(
            id = "seed",
            name = "Sunflower Seed",
            note = "Fun shell to crack open",
            kind = TreatKind.SUNFLOWER_SEED,
            contentmentBoost = 0.10f,
            energyBoost = 0.14f,
            trustBoost = 0.05f
        ),
        RatTreat(
            id = "cheddar",
            name = "Tiny Cheddar",
            note = "Classic nibble, small cube only",
            kind = TreatKind.CHEDDAR,
            contentmentBoost = 0.14f,
            energyBoost = 0.09f,
            trustBoost = 0.06f
        )
    )

    val actions: List<RatAction> = listOf(
        RatAction(
            id = "brux",
            label = "Brux & Boggle",
            mood = RatMood.BRUXING,
            statusText = "Chattering teeth softly — pure cozy bliss!"
        ),
        RatAction(
            id = "popcorn",
            label = "Popcorn Hop",
            mood = RatMood.POPCORNING,
            statusText = "Bouncing sideways across the blanket with joy!"
        ),
        RatAction(
            id = "groom",
            label = "Wash Whiskers",
            mood = RatMood.GROOMING,
            statusText = "Licking tiny front paws and sweeping behind both ears."
        ),
        RatAction(
            id = "nap",
            label = "Hammock Curl",
            mood = RatMood.NAPPING,
            statusText = "Tucked into a warm fleece pocket like a croissant."
        )
    )

    val breeds: List<RatBreedInfo> = listOf(
        RatBreedInfo(
            id = "dumbo_fawn",
            name = "Dumbo Fancy Rat",
            category = BreedCategory.EAR_TYPE,
            tagline = "Low-set, round saucer ears with a gentle, soulful expression",
            earType = "Dumbo (side-mounted, rounded)",
            coatType = "Smooth standard or plush velveteen",
            temperament = "Famously mellow, affectionate, and eager to perch on shoulders.",
            careTip = "Dumbo ears are purely an ear-placement trait — care is identical to top-eared rats, though their wide ear openings stay extra easy to inspect.",
            geneticsNote = "Recessive gene discovered in California in 1991; both parents must carry the Dumbo allele.",
            imageResId = R.drawable.img_breed_dumbo,
            stageVariety = RatVariety.DUMBO_FAWN
        ),
        RatBreedInfo(
            id = "hooded",
            name = "Hooded Fancy Rat",
            category = BreedCategory.MARKING,
            tagline = "Classic dark cowl over head and shoulders with a dorsal stripe",
            earType = "Standard top-set tulip ears",
            coatType = "Sleek, glossy standard guard hairs",
            temperament = "Bold explorers, clever puzzle solvers, and the original fancy rat icon.",
            careTip = "Provide multi-level climbing ropes, cardboard foraging boxes, and daily out-of-cage roaming.",
            geneticsNote = "One of the oldest domesticated rat markings, prized by Victorian rat fanciers in the 1800s.",
            imageResId = R.drawable.img_breed_hooded,
            stageVariety = RatVariety.HOODED
        ),
        RatBreedInfo(
            id = "siamese",
            name = "Seal Point Siamese",
            category = BreedCategory.MARKING,
            tagline = "Warm ivory coat toasted with cocoa points on nose, ears, and tail base",
            earType = "Top-set or Dumbo",
            coatType = "Velvety cream with temperature-sensitive shading",
            temperament = "Inquisitive, vocal bruxers that love cozy fleece tunnels.",
            careTip = "Cooler ambient temperatures actually deepen their nose and ear points slightly!",
            geneticsNote = "Himalayan/albino-series temperature-sensitive pigment enzyme produces darker extremities.",
            imageResId = R.drawable.img_breed_siamese,
            stageVariety = RatVariety.SIAMESE
        ),
        RatBreedInfo(
            id = "rex_blue",
            name = "Russian Blue Rex",
            category = BreedCategory.COAT_TYPE,
            tagline = "Plush, wavy lambskin curls with charming crinkled whiskers",
            earType = "Dumbo or Top-ear",
            coatType = "Curly Rex coat with dense metallic-slate ticking",
            temperament = "Sweet, cuddly lap-loungers that enjoy gentle behind-the-ear scritches.",
            careTip = "Avoid over-bathing; Rex fur naturally softens after the juvenile molt around 10 weeks.",
            geneticsNote = "Dominant Rex mutation curls both body fur and vibrissae (whiskers).",
            imageResId = null,
            stageVariety = RatVariety.REX_BLUE
        ),
        RatBreedInfo(
            id = "berkshire",
            name = "Cinnamon Berkshire",
            category = BreedCategory.MARKING,
            tagline = "Rich warm-chestnut back paired with a crisp snowy belly and socks",
            earType = "Standard upright",
            coatType = "Dense, warm-toned agouti-cinnamon coat",
            temperament = "Playful, food-motivated, and quick to learn spin or fetch tricks.",
            careTip = "Great candidates for clicker training using rolled oats or puffed rice rewards.",
            geneticsNote = "Named after the Berkshire pig pattern: solid upper coat with clean white underside and paws.",
            imageResId = null,
            stageVariety = RatVariety.BERKSHIRE
        )
    )

    val behaviors: List<RatBehavior> = listOf(
        RatBehavior(
            id = "brux_boggle",
            title = "Bruxing & Eye Boggling",
            cueLabel = "Soft rhythmic teeth chatter + rapid eye vibrate",
            meaningTag = "Deep Contentment",
            summary = "Rats grind their incisors to keep them trimmed and express pure comfort.",
            deepDive = "Because a rat's jaw muscles sit directly behind their eye sockets, intense happy bruxing pushes the eyes gently in and out — called boggling. It looks wild, but means your rat feels completely safe!",
            isPositive = true
        ),
        RatBehavior(
            id = "popcorning",
            title = "Popcorning",
            cueLabel = "Sudden springy hops & sideways leaps",
            meaningTag = "Pure Playful Joy",
            summary = "Young or excited rats burst into bouncy hops during free-roam time.",
            deepDive = "Most common in kittens and bonded mischief mates during fresh bedding day or pillow-fort play. Pair it with gentle hand-wrestling for instant bonding.",
            isPositive = true
        ),
        RatBehavior(
            id = "ultrasonic",
            title = "50 kHz 'Rat Giggle'",
            cueLabel = "Inaudible ultrasonic chirps during tickles",
            meaningTag = "Social Laughter",
            summary = "Scientists recorded rats emitting joyful 50 kHz chirps when gently tickled.",
            deepDive = "Neuroscientist Jaak Panksepp discovered that rats laugh in ultrasound during play and anticipation of treats — and they bond faster with caretakers who play-tickle them.",
            isPositive = true
        ),
        RatBehavior(
            id = "tail_wag",
            title = "Tail Wagging",
            cueLabel = "Sinuous S-curve whip of the tail tip",
            meaningTag = "High Excitement",
            summary = "Some relaxed rats wag their tails just like tiny dogs when stroked.",
            deepDive = "Usually seen during intense ear scritches or right before pouncing on a crinkle toy. Context matters: relaxed posture + wagging = bliss.",
            isPositive = true
        ),
        RatBehavior(
            id = "porphyrin",
            title = "Red Nose / Eye Specks",
            cueLabel = "Rust-red pigment around nostrils or eyelids",
            meaningTag = "Check Stress / Health",
            summary = "Not blood — it's porphyrin from the Harderian gland behind the eye.",
            deepDive = "A tiny smudge after waking up is normal before grooming, but heavy buildup signals stress, dusty bedding, or an upper respiratory flare-up needing a vet check.",
            isPositive = false
        ),
        RatBehavior(
            id = "puffed_fur",
            title = "Puffed Fur & Sidling",
            cueLabel = "Bristled coat while walking sideways",
            meaningTag = "Defensive / Tense",
            summary = "A rat trying to look bigger during unfamiliar introductions.",
            deepDive = "Common when meeting a strange rat on territory. Pause introductions, offer a neutral space, and let everyone decompress.",
            isPositive = false
        )
    )

    val pantryItems: List<PantryItem> = listOf(
        PantryItem("peas", "Frozen or Fresh Peas", FoodSafety.SAFE, "Rich in vitamins and hydration. Perfect for shallow water pea-fishing games.", "Serve 3–5 thawed peas in a shallow dish."),
        PantryItem("blueberries", "Blueberries", FoodSafety.SAFE, "Packed with antioxidants that support healthy aging.", "1–2 whole berries per rat."),
        PantryItem("oats", "Rolled Oats", FoodSafety.SAFE, "Gentle fiber and energy booster; great dry or warm with water.", "A small pinch or foraging sprinkle."),
        PantryItem("egg", "Cooked Boiled Egg", FoodSafety.SAFE, "High-quality protein for growing rats or seniors.", "1/4 of a plain boiled egg once or twice weekly."),
        PantryItem("broccoli", "Steamed Broccoli", FoodSafety.SAFE, "Cruciferous crunch packed with vitamin C and K.", "One bite-sized floret."),
        PantryItem("banana", "Fresh Banana", FoodSafety.SAFE, "Soft potassium treat; rats love holding slices in both paws.", "Thin coin slice; avoid dried chips with added sugar."),
        PantryItem("cheddar", "Mild Cheddar Cheese", FoodSafety.MODERATION, "Safe in tiny amounts, though high in fat and sodium.", "Pea-sized nibble occasionally."),
        PantryItem("yogurt", "Plain Unsweetened Yogurt", FoodSafety.MODERATION, "Helpful probiotics, especially during vet recovery.", "Tip of a spoon; avoid artificial sweeteners."),
        PantryItem("peanut_butter", "Thick Peanut Butter", FoodSafety.MODERATION, "Can pose a choking hazard because rats cannot vomit.", "Always thin out with warm water or serve on toast."),
        PantryItem("citrus", "Oranges & Citrus", FoodSafety.TOXIC, "D-limonene in citrus peel/oils is linked to kidney issues in male rats.", "Skip citrus altogether for bucks; choose berries instead."),
        PantryItem("raw_beans", "Raw Dried Beans", FoodSafety.TOXIC, "Contain lectins/hemagglutinin that cause severe digestive distress.", "Only serve thoroughly cooked beans."),
        PantryItem("green_potato", "Green Potato & Eyes", FoodSafety.TOXIC, "Contains solanine toxin in raw green skins and sprouts.", "Only plain, fully cooked white/sweet potato."),
        PantryItem("chocolate_dark", "Dark Chocolate & Caffeine", FoodSafety.TOXIC, "High theobromine and caffeine levels strain small hearts.", "Never feed dark chocolate, coffee, or soda."),
        PantryItem("soda", "Carbonated Drinks", FoodSafety.TOXIC, "Rats physically cannot burp, making fizz dangerously painful.", "Always stick to fresh filtered water.")
    )

    val facts: List<RatFact> = listOf(
        RatFact("1", "Tiny Mathematicians of Empathy", "In university studies, rats consistently chose to free a trapped cage-mate before opening a chamber filled with chocolate chips."),
        RatFact("2", "Built-In Balance Beam", "A rat's tail makes up roughly half its body length and acts as both a counterweight for climbing and a radiator to release excess heat."),
        RatFact("3", "Whiskers Like Radar", "Rats sweep their facial whiskers up to 8 times per second ('whisking') to map doorways, textures, and distances in total darkness."),
        RatFact("4", "Dreaming in Mazes", "MIT neuroscientists found that sleeping rats replay the exact hippocampus firing patterns of mazes they explored while awake."),
        RatFact("5", "Teeth Harder Than Iron", "Rat incisors grow continuously all their lives and have enamel harder than iron, kept neatly trimmed by daily bruxing and safe wood chews."),
        RatFact("6", "Clean as Cats", "Fancy rats spend hours grooming themselves and each other every day — often more tidily than house cats.")
    )
}

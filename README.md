# TrendTag: Social Hashtag Trends

TrendTag collects hashtags from social media posts and shows which ones are trending right now. It counts how often each hashtag is used, ranks them from most to least popular, and tracks how fast each one is growing so that new and rising trends are noticed early.

> Course project for **Data Structures and Algorithms 1** (Academic Year 2026-27).

---

## Why TrendTag?

Platforms such as Instagram, X (Twitter) and YouTube produce millions of posts every day, and most of them use hashtags. Hashtags show what people are talking about, but it is hard to tell which ones are really popular at a given moment. TrendTag makes that visible in a simple, easy-to-read way.

It can help:

- **Students** learning how data structures and algorithms solve real-life problems
- **Content creators** choosing the right hashtags for their posts
- **Small businesses** reaching more people with better-targeted hashtags

---

## Features

- Collects hashtags from social media posts
- Counts the usage of each hashtag
- Ranks hashtags from most to least popular
- Picks the top trending hashtags efficiently
- Measures hashtag growth over a period of time to detect rising trends early
- Shows results as a clean, easy-to-read list or chart
- Supports quick sorting and searching of hashtags

---

## Data Structures and Algorithms Used

| Concept | Purpose in TrendTag |
| --- | --- |
| **Hash map** | Counts how many times each hashtag is used |
| **Heap (priority queue)** | Picks the top trending hashtags quickly |
| **Sorting** | Arranges hashtags by popularity or growth |
| **Searching** | Finds a specific hashtag easily |

---

## How It Works

1. **Collect**: hashtags are extracted from social media posts.
2. **Count**: a hash map stores the number of times each hashtag appears.
3. **Rank**: a heap selects the top trending hashtags, and sorting orders them.
4. **Track growth**: usage is compared across time periods to spot rising hashtags.
5. **Display**: results are shown as a list or chart.

---

## Getting Started

> Fill in the commands below to match your implementation.

```bash
# clone the repository
git clone <your-repo-url>
cd TrendTag

# run the project
<your run command here>
```

---

## Project Structure

> Update this section to match your actual files.

```
TrendTag/
├── README.md
├── src/            # source code
├── data/           # sample hashtag data
└── docs/           # abstract and report
```

---

## Team

**Project Batch 17** | Department: FED | Faculty: Dr Nallabothu Shivakrishna

| S.no | Name | University ID | Branch |
| --- | --- | --- | --- |
| 1 | P.V. Rithwik | 2620030484 | CSE |
| 2 | S. Bavesh | 2620030486 | CSE |
| 3 | M. Sujan Tej | 2620030354 | CSE |

---

## Learning Outcomes

This project shows how core data structures and algorithms (hash maps, heaps, sorting and searching) are applied to a real-world problem: finding what is trending in a very large stream of data.

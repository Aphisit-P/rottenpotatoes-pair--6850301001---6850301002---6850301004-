# AI Draft Review

Reviewers: A and B
Checked against: docs/intent/movie-filter.md and SMART

| Action | Draft line or area | Reviewer decision |
|---|---|---|
| Kept | Supported rating set and exact label matching | Keep because this matches `Rating` and the Lab intent |
| Changed | Removed database, login, and web-API claims | Scope the implementation to plain Java for this Lab |
| Kept | Empty result without an exception | Keep for the valid but unmatched rating sad path |
| Changed | Made one-rating selection explicit | Confirmed open question Q2 is resolved as one rating per call |
| Added | Tie-break remains unresolved | Do not invent a tie rule unless a test requires one |
| Rejected | Added UI speed and parent-satisfaction metrics | Rejected as untestable and beyond the domain scope |

Kept: the supported rating set and the empty-list behavior.
Counts: Changed 2, Kept 3, Added 1, Rejected 1.
Customer proxy: not confirmed in this review record yet.

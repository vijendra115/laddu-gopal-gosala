# Architecture

Presentation (Compose) -> GosalaViewModel -> GosalaRepository -> Room implementation.

Development uses Room seed data and local StateFlow. The API package contains DTO/placeholders and no hardcoded base URL.

Role guards only permit customer, admin, or delivery routes for the matching DataStore role.

Booking validation verifies quantity, address, and cow capacity before insertion.

# this file is @generated
import typing as t

from ..serialization import StrEnum


class SearchMode(StrEnum):
    """How to interpret the free-text `search` term (logs explorer).

    - `Text` (default): a case-insensitive SUBSTRING match. The term is
      RE2-escaped so every metacharacter is literal — `health` matches
      `GET /healthz`, `a.b` matches only a literal `a.b`.
    - `Regex`: the term is a user-authored RE2 pattern, validated to compile
      before it is embedded. Still forced case-insensitive (a power user can
      override with an inline `(?-i)`).

    Both modes render to the same `~"(?i)…"` LogsQL regex filter on `_msg`; the
    only difference is whether the term is escaped (Text) or passed through
    (Regex). The term is always wrapped in a length-capped, quote/backslash
    escaped LogsQL string — never raw query syntax."""

    TEXT = "text"
    REGEX = "regex"


SearchModeLiteral: t.TypeAlias = t.Literal["text", "regex"]
"""The values of :class:`SearchMode`, which arguments take as plain strings too."""

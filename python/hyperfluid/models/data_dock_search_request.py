# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DataDockSearchRequest(BaseModel):
    """Curated request: the Bifrost hybrid-search knobs (fusion strategy,
    per-leg candidate limits, precomputed vectors, column weights) stay behind
    server-side defaults; callers say what to search, where, and how much."""

    catalog: str
    """Catalog containing the table."""

    columns: list[str]
    """Text columns the index is built over."""

    query: str
    """Text to search for; used for both keyword (BM25) and semantic legs."""

    schema: str
    """Schema containing the table."""

    table: str
    """Table to search."""

    limit: int | None | Unset = UNSET
    """Final number of results (default 20, max 100)."""

    max_bytes: int | None | Unset = UNSET
    """Optional byte budget for the returned records. Whole records are dropped from
    the tail of the ranking until the set fits, while `total` keeps reporting how
    many matched — so a caller can tell a bounded set from an exhausted one.

    Why a byte budget as well as `limit`: rows have no fixed size, so a count
    cannot express "fit in what I can read". A dozen hits are a few kilobytes on a
    corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the
    consumer — how much context it has — rather than to the data (#3234).

    Omit it for the previous behaviour: unbounded, however large the documents are."""

    return_columns: list[str] | None | Unset = UNSET
    """Columns each returned record carries; defaults to `columns`. List what a
    reader needs beside the searched text, such as a document name or an id.
    A row's `rls_labels` are never returned (#3788)."""


class _DataDockSearchRequestParamRequired(t.TypedDict):
    catalog: str
    """Catalog containing the table."""

    columns: list[str]
    """Text columns the index is built over."""

    query: str
    """Text to search for; used for both keyword (BM25) and semantic legs."""

    schema: str
    """Schema containing the table."""

    table: str
    """Table to search."""


class DataDockSearchRequestParam(_DataDockSearchRequestParamRequired, total=False):
    """The JSON of :class:`DataDockSearchRequest` as a dict, keyed by its JSON names: methods take either."""

    limit: int | None
    """Final number of results (default 20, max 100)."""

    max_bytes: int | None
    """Optional byte budget for the returned records. Whole records are dropped from
    the tail of the ranking until the set fits, while `total` keeps reporting how
    many matched — so a caller can tell a bounded set from an exhausted one.

    Why a byte budget as well as `limit`: rows have no fixed size, so a count
    cannot express "fit in what I can read". A dozen hits are a few kilobytes on a
    corpus of notes and 60 KB on a corpus of PDFs. The budget belongs to the
    consumer — how much context it has — rather than to the data (#3234).

    Omit it for the previous behaviour: unbounded, however large the documents are."""

    return_columns: list[str] | None
    """Columns each returned record carries; defaults to `columns`. List what a
    reader needs beside the searched text, such as a document name or an id.
    A row's `rls_labels` are never returned (#3788)."""

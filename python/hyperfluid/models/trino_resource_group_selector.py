# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class TrinoResourceGroupSelector(BaseModel):
    """One selector, matching a query against a group.

    Every criterion is optional and they combine with AND. A selector with no
    criterion at all matches everything, which is what makes the catch-all
    work — and why a user-authored one would swallow every selector after it."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "client_tags": "clientTags",
        "query_type": "queryType",
    }

    group: str
    """Dotted path of the group queries matching this selector are assigned to."""

    client_tags: list[str] | None = None
    """Tags the query must carry, all of them."""

    query_type: str | None | Unset = UNSET
    """`SELECT`, `INSERT`, `DELETE`, `DESCRIBE`, `EXPLAIN`, `DATA_DEFINITION`."""

    source: str | None | Unset = UNSET
    """Java regex over the client-declared source string."""

    user: str | None | Unset = UNSET
    """Java regex over the submitting principal. The only *authenticated*
    criterion here, and therefore the only one that is a fact rather than a
    claim: `source` and `client_tags` are set by the caller."""

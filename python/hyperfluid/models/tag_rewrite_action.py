# this file is @generated
import typing as t

from ..serialization import StrEnum


class TagRewriteAction(StrEnum):
    """What a rewrite does to the tags it names."""

    RENAME = "rename"
    MERGE = "merge"
    DELETE = "delete"


TagRewriteActionLiteral: t.TypeAlias = t.Literal["rename", "merge", "delete"]
"""The values of :class:`TagRewriteAction`, which arguments take as plain strings too."""

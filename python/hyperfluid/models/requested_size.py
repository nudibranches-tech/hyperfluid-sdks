# this file is @generated
import typing as t

from ..serialization import StrEnum


class RequestedSize(StrEnum):
    """The trial tier requested on the public form; maps to the `trial-s` /
    `trial-m` quota profiles (`quota_profile_slug`), prefilled as the default
    in the admin approve dialog."""

    S = "s"
    M = "m"


RequestedSizeLiteral: t.TypeAlias = t.Literal["s", "m"]
"""The values of :class:`RequestedSize`, which arguments take as plain strings too."""

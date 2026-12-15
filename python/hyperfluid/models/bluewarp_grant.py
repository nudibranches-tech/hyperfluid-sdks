# this file is @generated
import typing as t

from ..serialization import StrEnum


class BluewarpGrant(StrEnum):
    """A capability of a Bluewarp session. Increment 1 signs `view` and
    `control`; the four channel grants are reserved and refused by the signer."""

    VIEW = "view"
    CONTROL = "control"
    CLIPBOARD_TO_HOST = "clipboard_to_host"
    CLIPBOARD_FROM_HOST = "clipboard_from_host"
    FILE_TO_HOST = "file_to_host"
    FILE_FROM_HOST = "file_from_host"


BluewarpGrantLiteral: t.TypeAlias = t.Literal[
    "view",
    "control",
    "clipboard_to_host",
    "clipboard_from_host",
    "file_to_host",
    "file_from_host",
]
"""The values of :class:`BluewarpGrant`, which arguments take as plain strings too."""

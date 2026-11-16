# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScmCredentialSource(StrEnum):
    """The values of `ScmCredentialSource`; others are kept as received."""

    SECRET = "secret"
    MINTED = "minted"


ScmCredentialSourceLiteral: t.TypeAlias = t.Literal["secret", "minted"]
"""The values of :class:`ScmCredentialSource`, which arguments take as plain strings too."""

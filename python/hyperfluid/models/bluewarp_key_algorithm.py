# this file is @generated
import typing as t

from ..serialization import StrEnum


class BluewarpKeyAlgorithm(StrEnum):
    """`key_algorithm` of the mint body: the algorithm of the key the client
    generated (WebCrypto, non-extractable)."""

    ED25519 = "Ed25519"
    ES256 = "ES256"


BluewarpKeyAlgorithmLiteral: t.TypeAlias = t.Literal["Ed25519", "ES256"]
"""The values of :class:`BluewarpKeyAlgorithm`, which arguments take as plain strings too."""

# this file is @generated
import typing as t

from ..serialization import StrEnum


class StorageCheckKind(StrEnum):
    """One part of the organization's storage the tenant may see the state of."""

    ORGANIZATION = "organization"
    STORAGE = "storage"
    ACCESS_POLICY = "access_policy"
    ACCESS_TOKENS = "access_tokens"
    S3_GATEWAY = "s3_gateway"
    ENCRYPTION = "encryption"


StorageCheckKindLiteral: t.TypeAlias = t.Literal[
    "organization",
    "storage",
    "access_policy",
    "access_tokens",
    "s3_gateway",
    "encryption",
]
"""The values of :class:`StorageCheckKind`, which arguments take as plain strings too."""

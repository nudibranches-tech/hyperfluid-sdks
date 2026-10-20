# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResolveFailureReason(StrEnum):
    """Why a check produced no image. The app keeps running the last good one."""

    FETCH_FAILED = "FetchFailed"
    CREDENTIAL_NOT_FOUND = "CredentialNotFound"
    CREDENTIAL_REJECTED = "CredentialRejected"
    RATE_LIMITED = "RateLimited"
    INVALID_SOURCE = "InvalidSource"
    FILE_NOT_FOUND = "FileNotFound"
    INVALID_FILE = "InvalidFile"
    PULL_SECRET_NOT_FOUND = "PullSecretNotFound"
    TOO_MANY_TAGS = "TooManyTags"
    NO_MATCHING_TAG = "NoMatchingTag"


ResolveFailureReasonLiteral: t.TypeAlias = t.Literal[
    "FetchFailed",
    "CredentialNotFound",
    "CredentialRejected",
    "RateLimited",
    "InvalidSource",
    "FileNotFound",
    "InvalidFile",
    "PullSecretNotFound",
    "TooManyTags",
    "NoMatchingTag",
]
"""The values of :class:`ResolveFailureReason`, which arguments take as plain strings too."""

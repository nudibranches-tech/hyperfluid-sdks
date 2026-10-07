# this file is @generated
import typing as t

from ..serialization import StrEnum


class BucketField(StrEnum):
    """Which fact about a bucket an environment variable receives."""

    ENDPOINT = "endpoint"
    ENDPOINT_HOST = "endpointHost"
    USE_TLS = "useTls"
    BUCKET = "bucket"
    ACCESS_KEY_ID = "accessKeyId"
    SECRET_ACCESS_KEY = "secretAccessKey"
    REGION = "region"


BucketFieldLiteral: t.TypeAlias = t.Literal[
    "endpoint",
    "endpointHost",
    "useTls",
    "bucket",
    "accessKeyId",
    "secretAccessKey",
    "region",
]
"""The values of :class:`BucketField`, which arguments take as plain strings too."""

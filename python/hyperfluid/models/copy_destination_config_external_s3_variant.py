# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class CopyDestinationConfigExternalS3Variant(BaseModel):
    """A bucket on an S3-compatible server outside this environment, reached
    with a key the caller stored as a `json` secret."""

    bucket_name: str
    """Bucket name on the external server."""

    credentials_secret: SecretRef

    endpoint: str
    """Base URL of the S3 API, for example `https://s3.example.com`. `https`
    only unless the console allows insecure endpoints; never a host inside
    the cluster, a loopback or a link-local address."""

    type: t.Literal["external_s3"] = "external_s3"

    path_style: bool | None = None
    """Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    Defaults to `true`."""

    region: str | None = None
    """SigV4 signing region. Defaults to `us-east-1`."""

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""


class _CopyDestinationConfigExternalS3VariantParamRequired(t.TypedDict):
    bucket_name: str
    """Bucket name on the external server."""

    credentials_secret: SecretRef | SecretRefParam

    endpoint: str
    """Base URL of the S3 API, for example `https://s3.example.com`. `https`
    only unless the console allows insecure endpoints; never a host inside
    the cluster, a loopback or a link-local address."""

    type: t.Literal["external_s3"]


class CopyDestinationConfigExternalS3VariantParam(
    _CopyDestinationConfigExternalS3VariantParamRequired, total=False
):
    """The JSON of :class:`CopyDestinationConfigExternalS3Variant` as a dict, keyed by its JSON names: methods take either."""

    path_style: bool | None
    """Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    Defaults to `true`."""

    region: str | None
    """SigV4 signing region. Defaults to `us-east-1`."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

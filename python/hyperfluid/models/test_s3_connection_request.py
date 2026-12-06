# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class TestS3ConnectionRequest(BaseModel):
    """What a pipeline's `external_s3` block says, minus the prefix field, plus the
    prefix the probe lists under."""

    bucket_name: str
    """Bucket name on the external server."""

    credentials_secret: SecretRef | SecretRefParam

    endpoint: str
    """Base URL of the S3 API, for example `https://s3.example.com`. `https`
    only unless the console allows insecure endpoints; never a host inside
    the cluster, a loopback or a link-local address."""

    path_style: bool | None | Unset = UNSET
    """Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    Defaults to `true`."""

    region: str | None | Unset = UNSET
    """SigV4 signing region. Defaults to `us-east-1`."""

    prefix: str | None | Unset = UNSET
    """Prefix to list under. The probe asks for one key at most."""


class _TestS3ConnectionRequestParamRequired(t.TypedDict):
    bucket_name: str
    """Bucket name on the external server."""

    credentials_secret: SecretRef | SecretRefParam

    endpoint: str
    """Base URL of the S3 API, for example `https://s3.example.com`. `https`
    only unless the console allows insecure endpoints; never a host inside
    the cluster, a loopback or a link-local address."""


class TestS3ConnectionRequestParam(_TestS3ConnectionRequestParamRequired, total=False):
    """The JSON of :class:`TestS3ConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    path_style: bool | None
    """Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    Defaults to `true`."""

    region: str | None
    """SigV4 signing region. Defaults to `us-east-1`."""

    prefix: str | None
    """Prefix to list under. The probe asks for one key at most."""

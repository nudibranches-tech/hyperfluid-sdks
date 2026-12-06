# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class ExternalS3Bucket(BaseModel):
    """A bucket on an S3-compatible server outside this environment.

    Shared by every bucket enum's `ExternalS3` variant and flattened into it, so
    the wire shape is one flat object whose prefix field keeps the name its enum
    already uses. The access key is never carried here: `credentials_secret`
    names a `json` secret of the pipeline's own organization holding
    `{"access_key_id": "...", "secret_access_key": "..."}`, which the operator
    resolves at reconcile time."""

    bucket_name: str
    """Bucket name on the external server."""

    credentials_secret: SecretRef

    endpoint: str
    """Base URL of the S3 API, for example `https://s3.example.com`. `https`
    only unless the console allows insecure endpoints; never a host inside
    the cluster, a loopback or a link-local address."""

    path_style: bool | None = None
    """Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    Defaults to `true`."""

    region: str | None = None
    """SigV4 signing region. Defaults to `us-east-1`."""


class _ExternalS3BucketParamRequired(t.TypedDict):
    bucket_name: str
    """Bucket name on the external server."""

    credentials_secret: SecretRef | SecretRefParam

    endpoint: str
    """Base URL of the S3 API, for example `https://s3.example.com`. `https`
    only unless the console allows insecure endpoints; never a host inside
    the cluster, a loopback or a link-local address."""


class ExternalS3BucketParam(_ExternalS3BucketParamRequired, total=False):
    """The JSON of :class:`ExternalS3Bucket` as a dict, keyed by its JSON names: methods take either."""

    path_style: bool | None
    """Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    Defaults to `true`."""

    region: str | None
    """SigV4 signing region. Defaults to `us-east-1`."""

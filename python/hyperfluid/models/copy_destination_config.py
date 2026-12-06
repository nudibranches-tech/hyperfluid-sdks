# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .copy_destination_config_data_container_variant import (
    CopyDestinationConfigDataContainerVariant,
    CopyDestinationConfigDataContainerVariantParam,
)
from .copy_destination_config_external_s3_variant import (
    CopyDestinationConfigExternalS3Variant,
    CopyDestinationConfigExternalS3VariantParam,
)
from .copy_destination_config_harbor_bucket_variant import (
    CopyDestinationConfigHarborBucketVariant,
    CopyDestinationConfigHarborBucketVariantParam,
)

CopyDestinationConfig: t.TypeAlias = t.Annotated[
    CopyDestinationConfigDataContainerVariant
    | CopyDestinationConfigHarborBucketVariant
    | CopyDestinationConfigExternalS3Variant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "data_container": CopyDestinationConfigDataContainerVariant,
            "harbor_bucket": CopyDestinationConfigHarborBucketVariant,
            "external_s3": CopyDestinationConfigExternalS3Variant,
        },
    ),
]
"""Copy pipeline destination configuration (S3 bucket).

Symmetric with [`CopyS3SourceConfig`]. Two variants are accepted:

* **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
  The DataDock that owns the container is resolved automatically, and the
  shared-RGW path is attempted first with a fallback to the legacy per-DataDock
  Vault credentials.

* **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
  The bucket must exist and be Ready. **No legacy fallback** — if the Harbor
  has no `HarborStorageBinding` pointing at a Ready `OrgStorage`, the request
  fails immediately with a clear error.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

CopyDestinationConfigParam: t.TypeAlias = (
    CopyDestinationConfigDataContainerVariantParam
    | CopyDestinationConfigHarborBucketVariantParam
    | CopyDestinationConfigExternalS3VariantParam
)
"""The JSON of a :data:`CopyDestinationConfig` variant as a dict, its `type` naming it: methods take either."""

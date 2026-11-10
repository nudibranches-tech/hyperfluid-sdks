# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .copy_s3_source_config_data_container_variant import (
    CopyS3SourceConfigDataContainerVariant,
    CopyS3SourceConfigDataContainerVariantParam,
)
from .copy_s3_source_config_harbor_bucket_variant import (
    CopyS3SourceConfigHarborBucketVariant,
    CopyS3SourceConfigHarborBucketVariantParam,
)

CopyS3SourceConfig: t.TypeAlias = t.Annotated[
    CopyS3SourceConfigDataContainerVariant
    | CopyS3SourceConfigHarborBucketVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "data_container": CopyS3SourceConfigDataContainerVariant,
            "harbor_bucket": CopyS3SourceConfigHarborBucketVariant,
        },
    ),
]
"""S3 source configuration for S3-to-S3 copy.

Two variants are accepted:

* **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
  Behaves identically to `FileSorterSourceConfig::DataContainer`.

* **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
  The bucket must exist and be Ready. No legacy fallback.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

CopyS3SourceConfigParam: t.TypeAlias = (
    CopyS3SourceConfigDataContainerVariantParam
    | CopyS3SourceConfigHarborBucketVariantParam
)
"""The JSON of a :data:`CopyS3SourceConfig` variant as a dict, its `type` naming it: methods take either."""

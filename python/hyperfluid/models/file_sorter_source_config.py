# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .file_sorter_source_config_data_container_variant import (
    FileSorterSourceConfigDataContainerVariant,
    FileSorterSourceConfigDataContainerVariantParam,
)
from .file_sorter_source_config_external_s3_variant import (
    FileSorterSourceConfigExternalS3Variant,
    FileSorterSourceConfigExternalS3VariantParam,
)
from .file_sorter_source_config_harbor_bucket_variant import (
    FileSorterSourceConfigHarborBucketVariant,
    FileSorterSourceConfigHarborBucketVariantParam,
)

FileSorterSourceConfig: t.TypeAlias = t.Annotated[
    FileSorterSourceConfigDataContainerVariant
    | FileSorterSourceConfigHarborBucketVariant
    | FileSorterSourceConfigExternalS3Variant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "data_container": FileSorterSourceConfigDataContainerVariant,
            "harbor_bucket": FileSorterSourceConfigHarborBucketVariant,
            "external_s3": FileSorterSourceConfigExternalS3Variant,
        },
    ),
]
"""FileSorter source configuration (S3 bucket for unsorted files).

Two variants are accepted:

* **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
  The DataDock that owns the container is resolved automatically, and the
  shared-RGW path is attempted first with a fallback to the legacy per-DataDock
  Vault credentials.

* **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
  The bucket must exist and be Ready in the cluster. **No legacy fallback** —
  if the Harbor has no `HarborStorageBinding` pointing at a Ready `OrgStorage`,
  the request fails immediately with a clear error.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

FileSorterSourceConfigParam: t.TypeAlias = (
    FileSorterSourceConfigDataContainerVariantParam
    | FileSorterSourceConfigHarborBucketVariantParam
    | FileSorterSourceConfigExternalS3VariantParam
)
"""The JSON of a :data:`FileSorterSourceConfig` variant as a dict, its `type` naming it: methods take either."""

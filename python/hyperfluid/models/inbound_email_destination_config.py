# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .inbound_email_destination_config_data_container_variant import (
    InboundEmailDestinationConfigDataContainerVariant,
    InboundEmailDestinationConfigDataContainerVariantParam,
)
from .inbound_email_destination_config_harbor_bucket_variant import (
    InboundEmailDestinationConfigHarborBucketVariant,
    InboundEmailDestinationConfigHarborBucketVariantParam,
)

InboundEmailDestinationConfig: t.TypeAlias = t.Annotated[
    InboundEmailDestinationConfigDataContainerVariant
    | InboundEmailDestinationConfigHarborBucketVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "data_container": InboundEmailDestinationConfigDataContainerVariant,
            "harbor_bucket": InboundEmailDestinationConfigHarborBucketVariant,
        },
    ),
]
"""S3 destination for an inbound email pipeline.

Two variants are accepted:

* **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.

* **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
  The bucket must exist and be Ready. No legacy fallback.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

InboundEmailDestinationConfigParam: t.TypeAlias = (
    InboundEmailDestinationConfigDataContainerVariantParam
    | InboundEmailDestinationConfigHarborBucketVariantParam
)
"""The JSON of a :data:`InboundEmailDestinationConfig` variant as a dict, its `type` naming it: methods take either."""

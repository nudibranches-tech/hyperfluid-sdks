# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .pipeline_field_reference_bucket_variant import PipelineFieldReferenceBucketVariant
from .pipeline_field_reference_credential_variant import (
    PipelineFieldReferenceCredentialVariant,
)
from .pipeline_field_reference_shared_model_variant import (
    PipelineFieldReferenceSharedModelVariant,
)
from .pipeline_field_reference_table_variant import PipelineFieldReferenceTableVariant

PipelineFieldReference: t.TypeAlias = t.Annotated[
    PipelineFieldReferenceBucketVariant
    | PipelineFieldReferenceSharedModelVariant
    | PipelineFieldReferenceTableVariant
    | PipelineFieldReferenceCredentialVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "bucket": PipelineFieldReferenceBucketVariant,
            "shared_model": PipelineFieldReferenceSharedModelVariant,
            "table": PipelineFieldReferenceTableVariant,
            "credential": PipelineFieldReferenceCredentialVariant,
        },
    ),
]
"""The Hyperfluid resource a detail field's value refers to, so the console can
link to it instead of printing a dead string.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

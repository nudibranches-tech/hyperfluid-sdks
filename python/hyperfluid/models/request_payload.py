# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .request_payload_approval_rule_change_variant import (
    RequestPayloadApprovalRuleChangeVariant,
    RequestPayloadApprovalRuleChangeVariantParam,
)
from .request_payload_feature_variant import (
    RequestPayloadFeatureVariant,
    RequestPayloadFeatureVariantParam,
)
from .request_payload_llm_key_limit_variant import (
    RequestPayloadLlmKeyLimitVariant,
    RequestPayloadLlmKeyLimitVariantParam,
)
from .request_payload_permission_variant import (
    RequestPayloadPermissionVariant,
    RequestPayloadPermissionVariantParam,
)
from .request_payload_quota_variant import (
    RequestPayloadQuotaVariant,
    RequestPayloadQuotaVariantParam,
)

RequestPayload: t.TypeAlias = t.Annotated[
    RequestPayloadPermissionVariant
    | RequestPayloadApprovalRuleChangeVariant
    | RequestPayloadFeatureVariant
    | RequestPayloadQuotaVariant
    | RequestPayloadLlmKeyLimitVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "permission": RequestPayloadPermissionVariant,
            "approval_rule_change": RequestPayloadApprovalRuleChangeVariant,
            "feature": RequestPayloadFeatureVariant,
            "quota": RequestPayloadQuotaVariant,
            "llm_key_limit": RequestPayloadLlmKeyLimitVariant,
        },
    ),
]
"""The typed body of a request.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

RequestPayloadParam: t.TypeAlias = (
    RequestPayloadPermissionVariantParam
    | RequestPayloadApprovalRuleChangeVariantParam
    | RequestPayloadFeatureVariantParam
    | RequestPayloadQuotaVariantParam
    | RequestPayloadLlmKeyLimitVariantParam
)
"""The JSON of a :data:`RequestPayload` variant as a dict, its `kind` naming it: methods take either."""

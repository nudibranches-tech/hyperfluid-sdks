# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .argocd_notice_auto_sync_reenabled_outside_variant import (
    ArgocdNoticeAutoSyncReenabledOutsideVariant,
)
from .argocd_notice_paused_outside_hyperfluid_variant import (
    ArgocdNoticePausedOutsideHyperfluidVariant,
)
from .argocd_notice_revision_reverted_variant import ArgocdNoticeRevisionRevertedVariant
from .argocd_notice_sync_deferred_variant import ArgocdNoticeSyncDeferredVariant

ArgocdNotice: t.TypeAlias = t.Annotated[
    ArgocdNoticeAutoSyncReenabledOutsideVariant
    | ArgocdNoticeRevisionRevertedVariant
    | ArgocdNoticePausedOutsideHyperfluidVariant
    | ArgocdNoticeSyncDeferredVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "auto_sync_reenabled_outside": ArgocdNoticeAutoSyncReenabledOutsideVariant,
            "revision_reverted": ArgocdNoticeRevisionRevertedVariant,
            "paused_outside_hyperfluid": ArgocdNoticePausedOutsideHyperfluidVariant,
            "sync_deferred": ArgocdNoticeSyncDeferredVariant,
        },
    ),
]
"""Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

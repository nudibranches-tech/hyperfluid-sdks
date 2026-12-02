# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .argocd_origin_app_of_apps_variant import ArgocdOriginAppOfAppsVariant
from .argocd_origin_application_set_variant import ArgocdOriginApplicationSetVariant
from .argocd_origin_standalone_variant import ArgocdOriginStandaloneVariant

ArgocdOrigin: t.TypeAlias = t.Annotated[
    ArgocdOriginStandaloneVariant
    | ArgocdOriginApplicationSetVariant
    | ArgocdOriginAppOfAppsVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "standalone": ArgocdOriginStandaloneVariant,
            "application_set": ArgocdOriginApplicationSetVariant,
            "app_of_apps": ArgocdOriginAppOfAppsVariant,
        },
    ),
]
"""Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

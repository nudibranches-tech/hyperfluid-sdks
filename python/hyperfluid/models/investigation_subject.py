# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .investigation_subject_container_app_variant import (
    InvestigationSubjectContainerAppVariant,
    InvestigationSubjectContainerAppVariantParam,
)
from .investigation_subject_managed_postgresql_variant import (
    InvestigationSubjectManagedPostgresqlVariant,
    InvestigationSubjectManagedPostgresqlVariantParam,
)
from .investigation_subject_organization_variant import (
    InvestigationSubjectOrganizationVariant,
    InvestigationSubjectOrganizationVariantParam,
)

InvestigationSubject: t.TypeAlias = t.Annotated[
    InvestigationSubjectContainerAppVariant
    | InvestigationSubjectManagedPostgresqlVariant
    | InvestigationSubjectOrganizationVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "container_app": InvestigationSubjectContainerAppVariant,
            "managed_postgresql": InvestigationSubjectManagedPostgresqlVariant,
            "organization": InvestigationSubjectOrganizationVariant,
        },
    ),
]
"""Where the selected lines come from.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

InvestigationSubjectParam: t.TypeAlias = (
    InvestigationSubjectContainerAppVariantParam
    | InvestigationSubjectManagedPostgresqlVariantParam
    | InvestigationSubjectOrganizationVariantParam
)
"""The JSON of a :data:`InvestigationSubject` variant as a dict, its `kind` naming it: methods take either."""

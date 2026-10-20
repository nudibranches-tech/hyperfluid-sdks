# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecurityPolicy(StrEnum):
    """Security rules the platform sets for an organization.

    Unlike an [`OrgFeature`](crate::domain::feature_flags::models::OrgFeature)
    (a sellable entitlement under a Helm kill switch, with plan defaults), a
    security policy is posture: it tightens or relaxes how a product behaves,
    is set by platform admins only, and resolves as
    `org override ?? platform default ?? built-in default`."""

    CONTAINER_APPS_GIT_AUTO_SYNC = "container_apps_git_auto_sync"


SecurityPolicyLiteral: t.TypeAlias = t.Literal["container_apps_git_auto_sync"]
"""The values of :class:`SecurityPolicy`, which arguments take as plain strings too."""

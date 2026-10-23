// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HarborStorageBindingView</c> object.</summary>
public sealed partial record HarborStorageBindingView
{
    /// <summary>
    /// Full set of <c>.status.conditions</c> from the HarborStorageBinding CRD,
    /// surfaced to the UI so operators can see per-subsystem state
    /// (OrgStorageReady, TenantEnsured, OwnerUserEnsured, StsRoleReady,
    /// OwnerIamCapsRevoked).
    /// </summary>
    [JsonPropertyName("conditions")]
    public IReadOnlyList<ConditionView>? Conditions { get; init; }

    /// <summary>The <c>harbor_slug</c> property.</summary>
    [JsonPropertyName("harbor_slug")]
    public required string HarborSlug { get; init; }

    /// <summary>The <c>last_message</c> property.</summary>
    [JsonPropertyName("last_message")]
    public string? LastMessage { get; init; }

    /// <summary>The <c>last_transition_time</c> property.</summary>
    [JsonPropertyName("last_transition_time")]
    public DateTimeOffset? LastTransitionTime { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>The <c>owner_credentials_secret_ref</c> property.</summary>
    [JsonPropertyName("owner_credentials_secret_ref")]
    public string? OwnerCredentialsSecretRef { get; init; }

    /// <summary>The <c>owner_user_ensured</c> property.</summary>
    [JsonPropertyName("owner_user_ensured")]
    public required bool OwnerUserEnsured { get; init; }

    /// <summary>The <c>quota_gb</c> property.</summary>
    [JsonPropertyName("quota_gb")]
    public required int QuotaGb { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>rgw_user</c> property.</summary>
    [JsonPropertyName("rgw_user")]
    public string? RgwUser { get; init; }

    /// <summary>
    /// ARN of the per-Harbor STS IAM role registered in RGW. The console
    /// uses this to call <c>AssumeRoleWithWebIdentity</c> on behalf of users;
    /// surfacing it makes "is STS ready?" trivially diagnosable from the UI.
    /// </summary>
    [JsonPropertyName("sts_role_arn")]
    public string? StsRoleArn { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public required string Tenant { get; init; }

    /// <summary>The <c>tenant_ensured</c> property.</summary>
    [JsonPropertyName("tenant_ensured")]
    public required bool TenantEnsured { get; init; }

    /// <summary>
    /// Storage zone this tenant lives in (<c>"default"</c> for the primary).
    /// </summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HarborStorageBindingView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(HarborSlug, other.HarborSlug)
        && global::Hyperfluid.Equality.Equal(LastMessage, other.LastMessage)
        && global::Hyperfluid.Equality.Equal(LastTransitionTime, other.LastTransitionTime)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(OwnerCredentialsSecretRef, other.OwnerCredentialsSecretRef)
        && global::Hyperfluid.Equality.Equal(OwnerUserEnsured, other.OwnerUserEnsured)
        && global::Hyperfluid.Equality.Equal(QuotaGb, other.QuotaGb)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(RgwUser, other.RgwUser)
        && global::Hyperfluid.Equality.Equal(StsRoleArn, other.StsRoleArn)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(TenantEnsured, other.TenantEnsured)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(LastMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(LastTransitionTime));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerCredentialsSecretRef));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerUserEnsured));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(RgwUser));
        hash.Add(global::Hyperfluid.Equality.Hash(StsRoleArn));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(TenantEnsured));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

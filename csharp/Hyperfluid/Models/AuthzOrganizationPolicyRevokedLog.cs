// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Audit payload for a guardrail removed by cascade-GC on resource delete.
/// One entry is written per removed guardrail.
/// </summary>
public sealed partial record AuthzOrganizationPolicyRevokedLog
{
    /// <summary>
    /// The removed guardrail's action pattern (e.g. <c>secret:*</c> or <c>*</c>).
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>
    /// Id of the removed guardrail.
    /// </summary>
    [JsonPropertyName("policy_id")]
    public required Guid PolicyId { get; init; }

    /// <summary>
    /// The removed guardrail's resource-id pattern (e.g. <c>team-a/*</c>).
    /// </summary>
    [JsonPropertyName("resource_pattern")]
    public required string ResourcePattern { get; init; }

    /// <summary>
    /// Canonical path of the deleted resource (e.g. <c>team-a</c> or <c>team-a/sales-db</c>).
    /// </summary>
    [JsonPropertyName("triggering_resource_path")]
    public required string TriggeringResourcePath { get; init; }

    /// <summary>
    /// Resource family whose deletion triggered the cascade (e.g. <c>harbor</c>).
    /// </summary>
    [JsonPropertyName("triggering_resource_type")]
    public required string TriggeringResourceType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuthzOrganizationPolicyRevokedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(PolicyId, other.PolicyId)
        && global::Hyperfluid.Equality.Equal(ResourcePattern, other.ResourcePattern)
        && global::Hyperfluid.Equality.Equal(TriggeringResourcePath, other.TriggeringResourcePath)
        && global::Hyperfluid.Equality.Equal(TriggeringResourceType, other.TriggeringResourceType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(PolicyId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourcePattern));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggeringResourcePath));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggeringResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

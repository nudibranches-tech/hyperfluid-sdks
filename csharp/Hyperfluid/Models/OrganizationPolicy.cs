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
/// An org-global authorization guardrail (the restrictive counterpart to a
/// per-principal [<c>Grant</c>]). For any request matching <c>(action, resource)</c>,
/// access is denied unless every requirement holds — evaluated for *all*
/// principals, ANDed into the decision after the identity allow/deny pass.
/// </summary>
public sealed partial record OrganizationPolicy
{
    /// <summary>
    /// Action pattern: exact (<c>secret:read</c>) or <c>&lt;type&gt;:*</c> wildcard (<c>secret:*</c>).
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// All must hold for access; otherwise the guardrail denies.
    /// </summary>
    [JsonPropertyName("requirements")]
    public required IReadOnlyList<Condition> Requirements { get; init; }

    /// <summary>
    /// Resource id pattern within <c>resource_type</c> (exact / ancestor folder /
    /// <c>*</c>-suffixed wildcard, e.g. <c>prod/asia/*</c>).
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public required string ResourceType { get; init; }

    /// <summary>
    /// Two-tier key — see <c>Grant::resource_uuid</c>. <c>Some</c> = attached (the
    /// bucket-policy analogue, immune to slug-reuse snap-back); <c>None</c> = the
    /// org-global SCP pattern.
    /// </summary>
    [JsonPropertyName("resource_uuid")]
    public Guid? ResourceUuid { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationPolicy? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Requirements, other.Requirements)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(ResourceUuid, other.ResourceUuid)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Requirements));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

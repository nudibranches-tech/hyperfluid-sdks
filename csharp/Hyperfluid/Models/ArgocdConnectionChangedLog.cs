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
/// The organization admin created, changed or removed the Argo CD connection.
/// <c>resource_id</c> is the organization id.
/// </summary>
public sealed partial record ArgocdConnectionChangedLog
{
    /// <summary>
    /// Open pause and revision records the request closed as <c>abandoned</c>.
    /// </summary>
    [JsonPropertyName("abandoned_records")]
    public required int AbandonedRecords { get; init; }

    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required ArgocdConnectionAction Action { get; init; }

    /// <summary>
    /// The caller's validated Keycloak subject.
    /// </summary>
    [JsonPropertyName("actor")]
    public required Guid Actor { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>project</c> property.</summary>
    [JsonPropertyName("project")]
    public required string Project { get; init; }

    /// <summary>The <c>resource_id</c> property.</summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// Whether the request carried a new token (never the token itself).
    /// </summary>
    [JsonPropertyName("token_rotated")]
    public required bool TokenRotated { get; init; }

    /// <summary>
    /// Host (and port) of the Argo CD URL, nothing else of it.
    /// </summary>
    [JsonPropertyName("url_host")]
    public required string UrlHost { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdConnectionChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AbandonedRecords, other.AbandonedRecords)
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Project, other.Project)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(TokenRotated, other.TokenRotated)
        && global::Hyperfluid.Equality.Equal(UrlHost, other.UrlHost)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AbandonedRecords));
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Project));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenRotated));
        hash.Add(global::Hyperfluid.Equality.Hash(UrlHost));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

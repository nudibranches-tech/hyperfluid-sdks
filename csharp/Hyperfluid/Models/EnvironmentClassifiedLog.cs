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
/// An environment was labelled, or its discoverability changed (ADR-0077
/// cycle 2, B22). The label is organizational metadata, never a guess.
/// </summary>
public sealed partial record EnvironmentClassifiedLog
{
    /// <summary>
    /// <c>user:&lt;id&gt;</c> or <c>service_account:&lt;id&gt;</c> of whoever made the change.
    /// </summary>
    [JsonPropertyName("changed_by")]
    public required string ChangedBy { get; init; }

    /// <summary>
    /// The label after, absent when it was cleared.
    /// </summary>
    [JsonPropertyName("classification")]
    public string? Classification { get; init; }

    /// <summary>The <c>discoverable</c> property.</summary>
    [JsonPropertyName("discoverable")]
    public required bool Discoverable { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The label before (<c>production</c>, <c>staging</c>, <c>development</c>, <c>regulated</c>),
    /// absent when the environment was unlabelled.
    /// </summary>
    [JsonPropertyName("previous_classification")]
    public string? PreviousClassification { get; init; }

    /// <summary>The <c>previous_discoverable</c> property.</summary>
    [JsonPropertyName("previous_discoverable")]
    public required bool PreviousDiscoverable { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnvironmentClassifiedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChangedBy, other.ChangedBy)
        && global::Hyperfluid.Equality.Equal(Classification, other.Classification)
        && global::Hyperfluid.Equality.Equal(Discoverable, other.Discoverable)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PreviousClassification, other.PreviousClassification)
        && global::Hyperfluid.Equality.Equal(PreviousDiscoverable, other.PreviousDiscoverable)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Classification));
        hash.Add(global::Hyperfluid.Equality.Hash(Discoverable));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousClassification));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousDiscoverable));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

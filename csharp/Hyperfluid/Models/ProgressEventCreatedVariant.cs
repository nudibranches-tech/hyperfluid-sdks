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
/// The app exists, with its first version drafted when it has one.
/// </summary>
public sealed partial record ProgressEventCreatedVariant
{
    /// <summary>
    /// The draft Change of version 1, when the app was made from a drafted Spec.
    /// </summary>
    [JsonPropertyName("first_draft_id")]
    public Guid? FirstDraftId { get; init; }

    /// <summary>The <c>node</c> property.</summary>
    [JsonPropertyName("node")]
    public required Node Node { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "created";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProgressEventCreatedVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FirstDraftId, other.FirstDraftId)
        && global::Hyperfluid.Equality.Equal(Node, other.Node)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FirstDraftId));
        hash.Add(global::Hyperfluid.Equality.Hash(Node));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

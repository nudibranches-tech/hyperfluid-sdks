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
/// Create a node, step by step.
/// </summary>
public sealed partial record CreateStreamRequest
{
    /// <summary>
    /// Then start the Builder on version 1 (a product made from a drafted Spec), as
    /// <c>POST .../changes/{change_id}/build</c> would.
    /// </summary>
    [JsonPropertyName("build")]
    public bool? Build { get; init; }

    /// <summary>
    /// The caller's saved New product the app is made from: once the app exists, the draft is
    /// marked as used for it (kept, its pages sending on to the app's).
    /// </summary>
    [JsonPropertyName("draft_id")]
    public Guid? DraftId { get; init; }

    /// <summary>The <c>node</c> property.</summary>
    [JsonPropertyName("node")]
    public required CreateNodeRequest Node { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateStreamRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(DraftId, other.DraftId)
        && global::Hyperfluid.Equality.Equal(Node, other.Node)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(DraftId));
        hash.Add(global::Hyperfluid.Equality.Hash(Node));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

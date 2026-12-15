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
/// A model the organization's AI gateway offers this product.
/// </summary>
public sealed partial record OfferedModelView
{
    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>platform_hosted</c> property.</summary>
    [JsonPropertyName("platform_hosted")]
    public required bool PlatformHosted { get; init; }

    /// <summary>
    /// <c>chat</c>, <c>embeddings</c>, <c>ocr</c>, <c>vision</c>.
    /// </summary>
    [JsonPropertyName("purposes")]
    public required IReadOnlyList<string> Purposes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OfferedModelView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(PlatformHosted, other.PlatformHosted)
        && global::Hyperfluid.Equality.Equal(Purposes, other.Purposes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformHosted));
        hash.Add(global::Hyperfluid.Equality.Hash(Purposes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

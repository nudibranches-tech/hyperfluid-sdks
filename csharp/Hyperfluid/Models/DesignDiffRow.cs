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
/// One row of Change › Design.
/// </summary>
public sealed partial record DesignDiffRow
{
    /// <summary>The <c>after</c> property.</summary>
    [JsonPropertyName("after")]
    public DesignRender? After { get; init; }

    /// <summary>The <c>before</c> property.</summary>
    [JsonPropertyName("before")]
    public DesignRender? Before { get; init; }

    /// <summary>The <c>changed</c> property.</summary>
    [JsonPropertyName("changed")]
    public required bool Changed { get; init; }

    /// <summary>The <c>findings_fixed</c> property.</summary>
    [JsonPropertyName("findings_fixed")]
    public required IReadOnlyList<RenderFinding> FindingsFixed { get; init; }

    /// <summary>The <c>findings_new</c> property.</summary>
    [JsonPropertyName("findings_new")]
    public required IReadOnlyList<RenderFinding> FindingsNew { get; init; }

    /// <summary>The <c>screen_id</c> property.</summary>
    [JsonPropertyName("screen_id")]
    public required string ScreenId { get; init; }

    /// <summary>The <c>screen_key</c> property.</summary>
    [JsonPropertyName("screen_key")]
    public required string ScreenKey { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required DiffStatus Status { get; init; }

    /// <summary>The <c>width</c> property.</summary>
    [JsonPropertyName("width")]
    public required int Width { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DesignDiffRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(After, other.After)
        && global::Hyperfluid.Equality.Equal(Before, other.Before)
        && global::Hyperfluid.Equality.Equal(Changed, other.Changed)
        && global::Hyperfluid.Equality.Equal(FindingsFixed, other.FindingsFixed)
        && global::Hyperfluid.Equality.Equal(FindingsNew, other.FindingsNew)
        && global::Hyperfluid.Equality.Equal(ScreenId, other.ScreenId)
        && global::Hyperfluid.Equality.Equal(ScreenKey, other.ScreenKey)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Width, other.Width)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(After));
        hash.Add(global::Hyperfluid.Equality.Hash(Before));
        hash.Add(global::Hyperfluid.Equality.Hash(Changed));
        hash.Add(global::Hyperfluid.Equality.Hash(FindingsFixed));
        hash.Add(global::Hyperfluid.Equality.Hash(FindingsNew));
        hash.Add(global::Hyperfluid.Equality.Hash(ScreenId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScreenKey));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Width));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

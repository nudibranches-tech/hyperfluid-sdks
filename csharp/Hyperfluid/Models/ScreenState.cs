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
/// How a Screen looks in one situation, and how that situation is reached.
/// </summary>
public sealed partial record ScreenState
{
    /// <summary>
    /// The Role id it is seen as (<c>read_only</c>).
    /// </summary>
    [JsonPropertyName("as")]
    public string? As { get; init; }

    /// <summary>
    /// The API path that fails in this state.
    /// </summary>
    [JsonPropertyName("fail")]
    public string? Fail { get; init; }

    /// <summary>
    /// The data it is shown with.
    /// </summary>
    [JsonPropertyName("given")]
    public string? Given { get; init; }

    /// <summary>
    /// <c>default</c>, <c>empty</c>, <c>loading</c>, <c>error</c>, <c>read_only</c> or a snake_case name.
    /// </summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScreenState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(As, other.As)
        && global::Hyperfluid.Equality.Equal(Fail, other.Fail)
        && global::Hyperfluid.Equality.Equal(Given, other.Given)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(As));
        hash.Add(global::Hyperfluid.Equality.Hash(Fail));
        hash.Add(global::Hyperfluid.Equality.Hash(Given));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

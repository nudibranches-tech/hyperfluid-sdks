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
/// A resource the version adds, removes, or whose model now resolves to another one.
/// </summary>
public sealed partial record ResourceChange
{
    /// <summary>
    /// A model served by an outside provider.
    /// </summary>
    [JsonPropertyName("external")]
    public bool? External { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required YggResourceKind Kind { get; init; }

    /// <summary>
    /// The model it resolves to with the organization's offer.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// The monthly ceiling of a model's key in Production, in credits; absent for anything else.
    /// </summary>
    [JsonPropertyName("monthly_credits")]
    public long? MonthlyCredits { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required DeltaOp Op { get; init; }

    /// <summary>
    /// What a model is for (<c>chat</c>, <c>ocr</c>...).
    /// </summary>
    [JsonPropertyName("purpose")]
    public string? Purpose { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceChange? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(External, other.External)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(MonthlyCredits, other.MonthlyCredits)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(External));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthlyCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

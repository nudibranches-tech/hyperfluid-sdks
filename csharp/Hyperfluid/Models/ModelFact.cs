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
/// A model resource as a rule sees it.
/// </summary>
public sealed partial record ModelFact
{
    /// <summary>
    /// The model its config names; absent when it lets the platform pick one for its purpose.
    /// </summary>
    [JsonPropertyName("declared")]
    public string? Declared { get; init; }

    /// <summary>
    /// Served by an outside provider, as the organization's catalog declares its models (served or
    /// not right now). A model the catalog does not declare, or a catalog that could not be read,
    /// counts as outside: the rule asks rather than guesses.
    /// </summary>
    [JsonPropertyName("external")]
    public required bool External { get; init; }

    /// <summary>
    /// The model it resolves to with the organization's offer now, for display; absent when none
    /// fits. Never part of what an approval binds to: a model going down does not move it.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// What it is for (<c>chat</c>, <c>ocr</c>...); absent when its config does not read.
    /// </summary>
    [JsonPropertyName("purpose")]
    public string? Purpose { get; init; }

    /// <summary>
    /// The resource id.
    /// </summary>
    [JsonPropertyName("resource")]
    public required string Resource { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelFact? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Declared, other.Declared)
        && global::Hyperfluid.Equality.Equal(External, other.External)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(Resource, other.Resource)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Declared));
        hash.Add(global::Hyperfluid.Equality.Hash(External));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(Resource));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// A Screen of the Spec with everything the Design tab says of it.
/// </summary>
public sealed partial record DesignScreen
{
    /// <summary>The <c>components</c> property.</summary>
    [JsonPropertyName("components")]
    public required IReadOnlyList<DesignComponent> Components { get; init; }

    /// <summary>
    /// Renders that failed.
    /// </summary>
    [JsonPropertyName("failed")]
    public required int Failed { get; init; }

    /// <summary>
    /// The feature it belongs to (the folder of <c>specs/</c>).
    /// </summary>
    [JsonPropertyName("feature")]
    public string? Feature { get; init; }

    /// <summary>
    /// Findings over every state and width.
    /// </summary>
    [JsonPropertyName("findings")]
    public required int Findings { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>journeys</c> property.</summary>
    [JsonPropertyName("journeys")]
    public required IReadOnlyList<JourneyStepRef> Journeys { get; init; }

    /// <summary>
    /// The item key (<c>&lt;product&gt;/screen/s1</c>).
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>look</c> property.</summary>
    [JsonPropertyName("look")]
    public string? Look { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>The <c>purpose</c> property.</summary>
    [JsonPropertyName("purpose")]
    public required string Purpose { get; init; }

    /// <summary>
    /// Role ids.
    /// </summary>
    [JsonPropertyName("roles")]
    public required IReadOnlyList<string> Roles { get; init; }

    /// <summary>
    /// Need, Example, Access and Rule ids.
    /// </summary>
    [JsonPropertyName("serves")]
    public required IReadOnlyList<string> Serves { get; init; }

    /// <summary>The <c>states</c> property.</summary>
    [JsonPropertyName("states")]
    public required IReadOnlyList<DesignState> States { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>widths</c> property.</summary>
    [JsonPropertyName("widths")]
    public required IReadOnlyList<int> Widths { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DesignScreen? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Components, other.Components)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(Feature, other.Feature)
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Journeys, other.Journeys)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Look, other.Look)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(Serves, other.Serves)
        && global::Hyperfluid.Equality.Equal(States, other.States)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Widths, other.Widths)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Components));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(Feature));
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Journeys));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Look));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(Serves));
        hash.Add(global::Hyperfluid.Equality.Hash(States));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Widths));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

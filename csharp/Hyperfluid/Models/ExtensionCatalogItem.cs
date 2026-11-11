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
/// One catalog extension, as it applies to this instance.
/// </summary>
public sealed partial record ExtensionCatalogItem
{
    /// <summary>
    /// Whether this instance's engine offers it. <c>false</c> explains itself
    /// through <c>requires_engine</c>.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// <c>geospatial</c>, <c>federation</c>, <c>ai</c>, <c>search</c>, <c>indexing</c>, <c>types</c>,
    /// <c>utilities</c>, <c>observability</c> or <c>security</c>.
    /// </summary>
    [JsonPropertyName("category")]
    public required string Category { get; init; }

    /// <summary>The <c>declared</c> property.</summary>
    [JsonPropertyName("declared")]
    public DeclaredExtension? Declared { get; init; }

    /// <summary>The <c>depends_on</c> property.</summary>
    [JsonPropertyName("depends_on")]
    public required IReadOnlyList<string> DependsOn { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The extension opens outbound connections to hosts the tenant picks.
    /// </summary>
    [JsonPropertyName("network_egress")]
    public required bool NetworkEgress { get; init; }

    /// <summary>
    /// Engine (image flavour) the extension ships in, when it is not the
    /// default one.
    /// </summary>
    [JsonPropertyName("requires_engine")]
    public string? RequiresEngine { get; init; }

    /// <summary>
    /// Enabling it restarts the instances.
    /// </summary>
    [JsonPropertyName("requires_restart")]
    public required bool RequiresRestart { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public ExtensionStatus? Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExtensionCatalogItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(Category, other.Category)
        && global::Hyperfluid.Equality.Equal(Declared, other.Declared)
        && global::Hyperfluid.Equality.Equal(DependsOn, other.DependsOn)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NetworkEgress, other.NetworkEgress)
        && global::Hyperfluid.Equality.Equal(RequiresEngine, other.RequiresEngine)
        && global::Hyperfluid.Equality.Equal(RequiresRestart, other.RequiresRestart)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(Category));
        hash.Add(global::Hyperfluid.Equality.Hash(Declared));
        hash.Add(global::Hyperfluid.Equality.Hash(DependsOn));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NetworkEgress));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiresEngine));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiresRestart));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

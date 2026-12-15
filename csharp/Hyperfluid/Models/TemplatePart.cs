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
/// One deployable part of a template, with what runs it and what it keeps.
/// </summary>
public sealed partial record TemplatePart
{
    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public TemplateBucket? Bucket { get; init; }

    /// <summary>The <c>database</c> property.</summary>
    [JsonPropertyName("database")]
    public TemplateDatabase? Database { get; init; }

    /// <summary>
    /// The path the platform probes.
    /// </summary>
    [JsonPropertyName("health")]
    public required string Health { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required PartKind Kind { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>port</c> property.</summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>
    /// "Python 3.12".
    /// </summary>
    [JsonPropertyName("runtime")]
    public required string Runtime { get; init; }

    /// <summary>The <c>volume</c> property.</summary>
    [JsonPropertyName("volume")]
    public TemplateVolume? Volume { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TemplatePart? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(Database, other.Database)
        && global::Hyperfluid.Equality.Equal(Health, other.Health)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Runtime, other.Runtime)
        && global::Hyperfluid.Equality.Equal(Volume, other.Volume)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(Database));
        hash.Add(global::Hyperfluid.Equality.Hash(Health));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtime));
        hash.Add(global::Hyperfluid.Equality.Hash(Volume));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

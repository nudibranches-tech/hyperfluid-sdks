// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DeployFlinkSqlJobRequest</c> object.</summary>
public sealed partial record DeployFlinkSqlJobRequest
{
    /// <summary>
    /// The new deployment's name (same rules as a deployment's).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>parallelism</c> property.</summary>
    [JsonPropertyName("parallelism")]
    public required int Parallelism { get; init; }

    /// <summary>
    /// One <c>INSERT INTO</c> statement, at most 64 KiB, validated by the gateway's <c>EXPLAIN</c>.
    /// </summary>
    [JsonPropertyName("statement")]
    public required string Statement { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DeployFlinkSqlJobRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Parallelism, other.Parallelism)
        && global::Hyperfluid.Equality.Equal(Statement, other.Statement)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Parallelism));
        hash.Add(global::Hyperfluid.Equality.Hash(Statement));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

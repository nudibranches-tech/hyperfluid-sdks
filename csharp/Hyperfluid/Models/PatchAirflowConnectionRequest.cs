// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchAirflowConnectionRequest</c> object.</summary>
public sealed partial record PatchAirflowConnectionRequest
{
    /// <summary>The <c>bucket_ref</c> property.</summary>
    [JsonPropertyName("bucket_ref")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> BucketRef { get; init; }

    /// <summary>
    /// Travels with <c>trino_ref</c>, never alone: a target edit replaces the whole
    /// payload (see the <c>PATCH</c> handler), so changing the catalog of a Trino
    /// connection names its dock again in the same request. The console form
    /// reads both back from the projection, so it always has them to send.
    /// </summary>
    /// <remarks>
    /// Same charset as the create body's, and checked for the same reason.
    /// </remarks>
    [JsonPropertyName("catalog")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Catalog { get; init; }

    /// <summary>The <c>managed_postgresql_ref</c> property.</summary>
    [JsonPropertyName("managed_postgresql_ref")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> ManagedPostgresqlRef { get; init; }

    /// <summary>The <c>permission_level</c> property.</summary>
    [JsonPropertyName("permission_level")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<PermissionLevel?>))]
    public MaybeUnset<PermissionLevel?> PermissionLevel { get; init; }

    /// <summary>
    /// A collision challenge copied from the current safe projection. The
    /// controller consumes it once after its own final observation.
    /// </summary>
    [JsonPropertyName("takeover_challenge")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> TakeoverChallenge { get; init; }

    /// <summary>The <c>trino_ref</c> property.</summary>
    [JsonPropertyName("trino_ref")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> TrinoRef { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchAirflowConnectionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketRef, other.BucketRef)
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlRef, other.ManagedPostgresqlRef)
        && global::Hyperfluid.Equality.Equal(PermissionLevel, other.PermissionLevel)
        && global::Hyperfluid.Equality.Equal(TakeoverChallenge, other.TakeoverChallenge)
        && global::Hyperfluid.Equality.Equal(TrinoRef, other.TrinoRef)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlRef));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(TakeoverChallenge));
        hash.Add(global::Hyperfluid.Equality.Hash(TrinoRef));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

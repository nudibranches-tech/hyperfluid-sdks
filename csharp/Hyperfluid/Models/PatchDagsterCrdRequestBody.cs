// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchDagsterCrdRequestBody</c> object.</summary>
public sealed partial record PatchDagsterCrdRequestBody
{
    /// <summary>
    /// Image of the user-code (code location) gRPC server.
    /// </summary>
    [JsonPropertyName("code_location_image")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> CodeLocationImage { get; init; }

    /// <summary>
    /// Optional description (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>node_tier</c> property.</summary>
    [JsonPropertyName("node_tier")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NodeTier?>))]
    public MaybeUnset<NodeTier?> NodeTier { get; init; }

    /// <summary>
    /// Sleep mode: scale webserver + daemon to 0.
    /// </summary>
    [JsonPropertyName("sleep_mode")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> SleepMode { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>
    /// Number of Dagster webserver replicas (0-10).
    /// </summary>
    [JsonPropertyName("webserver_replicas")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> WebserverReplicas { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchDagsterCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CodeLocationImage, other.CodeLocationImage)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(NodeTier, other.NodeTier)
        && global::Hyperfluid.Equality.Equal(SleepMode, other.SleepMode)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(WebserverReplicas, other.WebserverReplicas)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CodeLocationImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeTier));
        hash.Add(global::Hyperfluid.Equality.Hash(SleepMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(WebserverReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

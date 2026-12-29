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
/// The <c>storage</c>/<c>egress</c>/<c>scm</c>/<c>head</c>/<c>task_quota</c> fields below are
/// <c>Option&lt;Option&lt;T&gt;&gt;</c> (the <c>double_option</c> deserializer distinguishes
/// omitted / <c>null</c> / a value) and, like every other <c>Option&lt;Struct&gt;</c> field
/// in this crate, render in the generated OpenAPI as
/// <c>{"$ref": ..., "nullable": true}</c>.
/// </summary>
public sealed partial record PatchNextflowCrdRequestBody
{
    /// <summary>
    /// Replace the environment's bucket list. Omitted = unchanged; an empty
    /// list clears it.
    /// </summary>
    [JsonPropertyName("buckets")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Buckets { get; init; }

    /// <summary>
    /// Replace the environment's Nextflow config text. Omitted = unchanged;
    /// <c>null</c> (or an empty string) clears it.
    /// </summary>
    [JsonPropertyName("config")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Config { get; init; }

    /// <summary>
    /// Optional description.
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NextflowEgressRequest?>))]
    public MaybeUnset<NextflowEgressRequest?> Egress { get; init; }

    /// <summary>The <c>head</c> property.</summary>
    [JsonPropertyName("head")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NextflowHeadRequest?>))]
    public MaybeUnset<NextflowHeadRequest?> Head { get; init; }

    /// <summary>
    /// Override the platform Nextflow runtime image. Omitted = unchanged;
    /// <c>null</c> (or an empty string) clears the pin back to the platform
    /// default.
    /// </summary>
    [JsonPropertyName("runtime_image")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> RuntimeImage { get; init; }

    /// <summary>The <c>scm</c> property.</summary>
    [JsonPropertyName("scm")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NextflowScmRequest?>))]
    public MaybeUnset<NextflowScmRequest?> Scm { get; init; }

    /// <summary>The <c>storage</c> property.</summary>
    [JsonPropertyName("storage")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NextflowStorageRequest?>))]
    public MaybeUnset<NextflowStorageRequest?> Storage { get; init; }

    /// <summary>
    /// User-defined tags, under the platform
    /// tag rule: at most 20, each 1 to 64 bytes; the tags already stored are
    /// accepted as they are.
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>The <c>task_quota</c> property.</summary>
    [JsonPropertyName("task_quota")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NextflowTaskQuotaRequest?>))]
    public MaybeUnset<NextflowTaskQuotaRequest?> TaskQuota { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchNextflowCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Buckets, other.Buckets)
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Head, other.Head)
        && global::Hyperfluid.Equality.Equal(RuntimeImage, other.RuntimeImage)
        && global::Hyperfluid.Equality.Equal(Scm, other.Scm)
        && global::Hyperfluid.Equality.Equal(Storage, other.Storage)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(TaskQuota, other.TaskQuota)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Buckets));
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Head));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Scm));
        hash.Add(global::Hyperfluid.Equality.Hash(Storage));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskQuota));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

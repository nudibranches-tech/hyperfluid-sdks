// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Runtime engine for serving the model.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelRuntime>))]
public readonly partial record struct ModelRuntime(string Value) : IStringEnum<ModelRuntime>
{
    /// <summary><c>vllm</c></summary>
    public static ModelRuntime Vllm { get; } = new("vllm");

    /// <summary><c>tgi</c></summary>
    public static ModelRuntime Tgi { get; } = new("tgi");

    /// <summary><c>external</c></summary>
    public static ModelRuntime External { get; } = new("external");

    /// <summary><c>encoder</c></summary>
    public static ModelRuntime Encoder { get; } = new("encoder");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "vllm" or "tgi" or "external" or "encoder";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>vllm</c></summary>
        public const string Vllm = "vllm";

        /// <summary><c>tgi</c></summary>
        public const string Tgi = "tgi";

        /// <summary><c>external</c></summary>
        public const string External = "external";

        /// <summary><c>encoder</c></summary>
        public const string Encoder = "encoder";
    }

    static ModelRuntime IStringEnum<ModelRuntime>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelRuntime(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

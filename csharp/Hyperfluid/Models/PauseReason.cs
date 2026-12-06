// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PauseReason>))]
public readonly partial record struct PauseReason(string Value) : IStringEnum<PauseReason>
{
    /// <summary><c>model_busy</c></summary>
    public static PauseReason ModelBusy { get; } = new("model_busy");

    /// <summary><c>credits_unavailable</c></summary>
    public static PauseReason CreditsUnavailable { get; } = new("credits_unavailable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "model_busy" or "credits_unavailable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>model_busy</c></summary>
        public const string ModelBusy = "model_busy";

        /// <summary><c>credits_unavailable</c></summary>
        public const string CreditsUnavailable = "credits_unavailable";
    }

    static PauseReason IStringEnum<PauseReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PauseReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdOperationPhase>))]
public readonly partial record struct ArgocdOperationPhase(string Value) : IStringEnum<ArgocdOperationPhase>
{
    /// <summary><c>running</c></summary>
    public static ArgocdOperationPhase Running { get; } = new("running");

    /// <summary><c>succeeded</c></summary>
    public static ArgocdOperationPhase Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static ArgocdOperationPhase Failed { get; } = new("failed");

    /// <summary><c>error</c></summary>
    public static ArgocdOperationPhase Error { get; } = new("error");

    /// <summary><c>terminating</c></summary>
    public static ArgocdOperationPhase Terminating { get; } = new("terminating");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "succeeded" or "failed" or "error" or "terminating";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>error</c></summary>
        public const string Error = "error";

        /// <summary><c>terminating</c></summary>
        public const string Terminating = "terminating";
    }

    static ArgocdOperationPhase IStringEnum<ArgocdOperationPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdOperationPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

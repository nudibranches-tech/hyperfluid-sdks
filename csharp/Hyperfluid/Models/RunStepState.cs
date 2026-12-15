// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RunStepState>))]
public readonly partial record struct RunStepState(string Value) : IStringEnum<RunStepState>
{
    /// <summary><c>done</c></summary>
    public static RunStepState Done { get; } = new("done");

    /// <summary><c>active</c></summary>
    public static RunStepState Active { get; } = new("active");

    /// <summary><c>todo</c></summary>
    public static RunStepState Todo { get; } = new("todo");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "done" or "active" or "todo";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>done</c></summary>
        public const string Done = "done";

        /// <summary><c>active</c></summary>
        public const string Active = "active";

        /// <summary><c>todo</c></summary>
        public const string Todo = "todo";
    }

    static RunStepState IStringEnum<RunStepState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RunStepState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
